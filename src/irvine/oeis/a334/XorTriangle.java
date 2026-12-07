package irvine.oeis.a334;

import java.util.ArrayList;
import java.util.List;

import irvine.math.api.Matrix;
import irvine.math.matrix.BinaryMatrixFactory;
import irvine.math.matrix.DefaultBinaryMatrix;
import irvine.math.z.Z;

/**
 * Rows and boundary conditions of an XOR triangle.
 * @author Gregory Morse
 */
final class XorTriangle {

  private Z mRow;
  private int mWidth;

  XorTriangle(final Z n) {
    mRow = n;
    mWidth = n.bitLength();
  }

  boolean hasNext() {
    return mWidth > 0;
  }

  Z next() {
    final Z res = mRow;
    mRow = mRow.xor(mRow.shiftRight(1)).clearBit(--mWidth);
    return res;
  }

  // The k-th right boundary bit is the XOR of input bits j that
  // are submasks of k (Lucas's theorem modulo 2).
  // Equating the right boundary to the top row enforces 120-degree
  // rotational symmetry: each row is uniquely determined by the one above.
  private static Matrix<Boolean> fixedSpace(final int width) {
    final DefaultBinaryMatrix mat = (DefaultBinaryMatrix) BinaryMatrixFactory.create(width, width);
    for (int k = 0; k < width; ++k) {
      for (int j = k; ; j = (j - 1) & k) {
        mat.set(j, k, true);
        if (j == 0) {
          break;
        }
      }
      final int j = width - 1 - k;
      mat.set(j, k, !mat.get(j, k));
    }
    return mat.linearDependencies(width);
  }

  static Z count(final int width) {
    final Matrix<Boolean> space = fixedSpace(width);
    for (long k = 0; k < space.rows(); ++k) {
      if (space.get(k, width - 1)) {
        // The leading coordinate is a nonzero linear functional.
        return Z.ONE.shiftLeft((int) space.rows() - 1);
      }
    }
    return Z.ZERO;
  }

  // Reduced basis with high-bit pivots: selecting free pivot coordinates
  // in increasing order gives the words in increasing numeric order.
  static List<Z> basis(final int width) {
    final Matrix<Boolean> space = fixedSpace(width);
    final Z[] pivot = new Z[width];
    for (long k = 0; k < space.rows(); ++k) {
      Z v = Z.ZERO;
      for (int j = 0; j < width; ++j) {
        if (space.get(k, j)) {
          v = v.setBit(j);
        }
      }
      while (!v.isZero()) {
        final int h = v.bitLength() - 1;
        if (pivot[h] == null) {
          pivot[h] = v;
          break;
        }
        v = v.xor(pivot[h]);
      }
    }
    final List<Z> res = new ArrayList<>();
    if (pivot[width - 1] != null) {
      for (int k = 0; k < width; ++k) {
        if (pivot[k] != null) {
          res.add(pivot[k]);
          for (int j = k + 1; j < width; ++j) {
            if (pivot[j] != null && pivot[j].testBit(k)) {
              pivot[j] = pivot[j].xor(pivot[k]);
            }
          }
        }
      }
    }
    return res;
  }
}
