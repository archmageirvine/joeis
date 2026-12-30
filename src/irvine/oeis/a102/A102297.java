package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a002.A002808;

/**
 * A102297 Number of distinct divisors of n+1 where n and n+1 are composite or twin composite numbers.
 * @author Gregory Morse
 */
public class A102297 extends A002808 {

  private final boolean mSecond;
  private final boolean mMultiplicity;

  /** Construct the sequence. */
  public A102297() {
    this(true, false);
  }

  protected A102297(final boolean second, final boolean multiplicity) {
    mSecond = second;
    mMultiplicity = multiplicity;
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (n.add(1).isProbablePrime());
    return (mMultiplicity ? Functions.BIG_OMEGA : Functions.OMEGA).z(mSecond ? n.add(1) : n);
  }
}
