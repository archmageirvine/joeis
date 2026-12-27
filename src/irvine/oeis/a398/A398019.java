package irvine.oeis.a398;

/**
 * A398019 Decimal expansion of Sum_{k&gt;=1} theta(k) * log(k) / k^2, where theta(k) is the number of unitary divisors of k (A034444).
 * @author Gregory Morse
 */
public class A398019 extends A398008 {

  /** Construct the sequence. */
  public A398019() {
    super(1, 2, -1);
  }
}
