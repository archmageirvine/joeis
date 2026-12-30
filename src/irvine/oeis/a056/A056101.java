package irvine.oeis.a056;

import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a059.A059048;

/**
 * A056101 Number of 8-antichain covers of a labeled n-set.
 * @author Gregory Morse
 */
public class A056101 extends AbstractSequence {

  private final Map<Integer, Z> mWeights;
  private final Z mFactorial;
  private int mN;

  protected A056101(final int offset, final int sets) {
    super(offset);
    mN = offset - 1;
    mWeights = A059048.weights(sets);
    mFactorial = Functions.FACTORIAL.z(sets);
  }

  /** Construct the sequence. */
  public A056101() {
    this(5, 8);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : mWeights.entrySet()) {
      // A cover excludes the all-zero column.
      sum = sum.add(e.getValue().multiply(Z.valueOf(e.getKey() - 1).pow(mN)));
    }
    return sum.divide(mFactorial);
  }
}
