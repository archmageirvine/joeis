package irvine.oeis.a397;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a396.A396840;

/**
 * A397589 a(n) = Sum_{k=0..n-1} A396840(n-1,k) * a(k) for n &gt; 0, with a(0) = 1, where A396840(n,k) = H(n)/(H(k)*H(n-k)) and H(n) = Product_{k=0..n} k^k is the hyperfactorial of n (A002109).
 * @author Gregory Morse
 */
public class A397589 extends Sequence0 {

  private final Sequence mTriangle;
  private final List<Z> mTerms = new ArrayList<>();

  protected A397589(final Sequence triangle) {
    mTriangle = triangle;
  }

  /** Construct the sequence. */
  public A397589() {
    this(new A396840());
  }

  @Override
  public Z next() {
    Z sum = mTerms.isEmpty() ? Z.ONE : Z.ZERO;
    for (final Z t : mTerms) {
      sum = sum.add(mTriangle.next().multiply(t));
    }
    mTerms.add(sum);
    return sum;
  }
}
