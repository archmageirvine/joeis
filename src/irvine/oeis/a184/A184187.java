package irvine.oeis.a184;

import irvine.math.api.Matrix;
import irvine.math.graph.MatulaTree;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A184187 Triangle read by rows: row n contains the coefficients (of the increasing powers of the variable) of the characteristic polynomial of the distance matrix of the rooted tree having Matula-G\u00f6bel number n.
 * @author Gregory Morse
 */
public class A184187 extends Sequence1 {

  /** Matrices associated with the tree. */
  public enum Type {
    /** Pairwise distances. */
    DISTANCE,
    /** Graph Laplacian. */
    LAPLACIAN,
    /** Adjacency matrix. */
    ADJACENCY
  }

  private final Type mType;
  private long mN = 0;
  private Polynomial<Z> mRow;
  private int mK = 0;

  protected A184187(final Type type) {
    mType = type;
  }

  /** Construct the sequence. */
  public A184187() {
    this(Type.DISTANCE);
  }

  /**
   * Construct the indicated matrix in preorder.
   * @param n Matula-Goebel number
   * @param type matrix type
   * @return the matrix
   */
  public static Matrix<Z> matrix(final long n, final Type type) {
    final MatulaTree.Node[] nodes = new MatulaTree(n).nodes().toArray(MatulaTree.Node[]::new);
    final Matrix<Z> m = new DefaultMatrix<>(nodes.length, nodes.length, Z.ZERO);
    for (int i = 0; i < nodes.length; ++i) {
      if (type == Type.LAPLACIAN) {
        m.set(i, i, Z.valueOf(nodes[i].degree()));
      }
      for (int j = 0; j < i; ++j) {
        if (type == Type.DISTANCE || nodes[i].parent() == nodes[j]) {
          final Z value = type == Type.DISTANCE ? Z.valueOf(nodes[i].distance(nodes[j])) : type == Type.LAPLACIAN ? Z.NEG_ONE : Z.ONE;
          m.set(i, j, value);
          m.set(j, i, value);
        }
      }
    }
    return m;
  }

  @Override
  public Z next() {
    if (mRow == null || mK > mRow.degree()) {
      final Matrix<Z> m = matrix(++mN, mType);
      mRow = new MatrixRing<>(m.rows(), IntegerField.SINGLETON).characteristicPolynomial(m);
      mK = 0;
    }
    return mRow.coeff(mK++);
  }
}
