package irvine.oeis.a140;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A140901 Number of 3 X 5 matrices with elements in 0..n with each row and each column in nondecreasing order. 3,5,n can be permuted, see formula.
 * @author Georg Fischer
 */
public class A140901 extends HolonomicRecurrence {

  // Coefficients of sign * (x + start) ... (x + start + count - 1).
  private static Z[] product(final int start, final int count, final Z sign) {
    final Z[] p = new Z[count + 1];
    p[0] = sign;
    for (int k = 0; k < count; ++k) {
      p[k + 1] = p[k];
      for (int j = k; j > 0; --j) {
        p[j] = p[j].multiply(start + k).add(p[j - 1]);
      }
      p[0] = p[0].multiply(start + k);
    }
    return p;
  }

  /** Construct the sequence. */
  public A140901() {
    this(0, 5, 3);
  }

  /**
   * Generic constructor with parameters
   * @param offset first index
   * @param rows number of matrix rows
   * @param cols number of matrix columns
   */
  public A140901(final int offset, final int rows, final int cols) {
    super(offset, new ArrayList<>(), new Z[] {Z.ONE}, 0);
    mPolyList.add(new Z[] {Z.ZERO});
    mPolyList.add(product(rows, cols, Z.NEG_ONE));
    mPolyList.add(product(0, cols, Z.ONE));
    initialize();
  }

  /**
   * Main method.
   * @param args command line arguments: rows, cols
   */
  public static void main(final String[] args) {
    int iarg = 0;
    int rows = 7;
    int cols = 3;
    if (args.length > 0) {
      try {
        rows = Integer.parseInt(args[iarg++]);
        cols = Integer.parseInt(args[iarg++]);
      } catch (final Throwable exc) { // silently assume defaults
      }
    }
    final A140901 seq = new A140901(0, rows, cols);
    System.out.println("make runholo MATRIX=\"" + seq.getPolyString() + "\" INIT=\"" + seq.getInitString() + "\"");
    for (int i = 0; i < 16; ++i) {
      System.out.print(seq.next() + ", ");
    }
    System.out.println();
  } // main
}
