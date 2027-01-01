package irvine.oeis.a324;

/**
 * A324830 Number of divisors d of n such that A323243(d) is a multiple of 3.
 * @author Gregory Morse
 */
public class A324830 extends A324826 {

  /** Construct the sequence. */
  public A324830() {
    super(3, r -> r == 0);
  }
}
