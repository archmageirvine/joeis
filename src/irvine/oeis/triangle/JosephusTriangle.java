package irvine.oeis.triangle;

import java.util.function.IntToLongFunction;

import irvine.math.Josephus;
import irvine.math.z.Z;

/**
 * Triangle of positions of successively eliminated people.
 * @author Gregory Morse
 */
public class JosephusTriangle extends Triangle {

  private final IntToLongFunction mStep;

  /**
   * Construct the triangle.
   * @param step positive counting step as a function of the elimination number
   */
  public JosephusTriangle(final IntToLongFunction step) {
    super(1);
    mStep = step;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return Z.valueOf(Josephus.eliminated(n + 1, k + 1, mStep));
  }
}
