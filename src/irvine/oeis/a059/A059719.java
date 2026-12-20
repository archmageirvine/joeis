package irvine.oeis.a059;

/**
 * A059719 a(1)=2, a(n) is a k(n)-almost prime; m is an A-almost prime (for 1 &lt; A); a(n) = smallest number m&gt;a(n-1) such that m-a(i) is a (A-k(i))-almost prime for i = 1,..,n-1.
 * @author Sean A. Irvine
 */
public class A059719 extends A059391 {

  protected A059719(final long start) {
    super(start);
  }

  /** Construct the sequence. */
  public A059719() {
    this(2);
  }

  @Override
  protected long argument(final long m, final long t) {
    return m - t;
  }

  @Override
  protected int required(final int omega, final int previous) {
    return omega > 1 ? omega - previous : -1;
  }
}
