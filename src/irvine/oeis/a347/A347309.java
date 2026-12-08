package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A347309 a(n) = gcd(b(n-1)+1, b(n)), where b is A347113.
 * @author Gregory Morse
 */
public class A347309 extends AbstractSequence {

  /** Construct the sequence. */
  public A347309() {
    super(2);
  }

  private final Sequence mA = new A347113();
  private Z mPrevious = mA.next();
  @Override
  public Z next() {
    final Z term = mA.next();
    final Z gcd = mPrevious.add(1).gcd(term);
    mPrevious = term;
    return gcd;
  }
}
