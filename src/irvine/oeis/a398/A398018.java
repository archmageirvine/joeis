package irvine.oeis.a398;

/**
 * A398018 Decimal expansion of -Sum_{k&gt;=1} lambda(k) * d(k)^2 * log(k) / k^2, where lambda is Liouville's function (A008836), and d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A398018 extends A398008 {

  /** Construct the sequence. */
  public A398018() {
    super(0, -4, 3);
  }
}
