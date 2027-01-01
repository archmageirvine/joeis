package irvine.oeis.a324;

/**
 * A324831 Number of divisors d of n such that A323243(d) == 1 (mod 3).
 * @author Gregory Morse
 */
public class A324831 extends A324826 {

  /** Construct the sequence. */
  public A324831() {
    super(3, r -> r == 1);
  }
}
