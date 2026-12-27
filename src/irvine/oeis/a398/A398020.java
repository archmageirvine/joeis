package irvine.oeis.a398;

/**
 * A398020 Decimal expansion of -Sum_{k&gt;=1} lambda(k) * theta(k) * log(k) / k^2, where lambda is Liouville's function (A008836), and theta(k) is the number of unitary divisors of k (A034444).
 * @author Gregory Morse
 */
public class A398020 extends A398008 {

  /** Construct the sequence. */
  public A398020() {
    super(0, -2, 1);
  }
}
