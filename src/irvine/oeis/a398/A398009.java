package irvine.oeis.a398;

/**
 * A398009 Decimal expansion of Sum_{k&gt;=1} d(k^2) * log(k) / k^2, where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A398009 extends A398008 {

  /** Construct the sequence. */
  public A398009() {
    super(1, 3, -1);
  }
}
