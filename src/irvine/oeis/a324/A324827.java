package irvine.oeis.a324;

/**
 * A324827 Number of divisors d of n such that A323243(d) is either 2 or 3 (mod 4).
 * @author Gregory Morse
 */
public class A324827 extends A324826 {

  /** Construct the sequence. */
  public A324827() {
    super(4, r -> r >= 2);
  }
}
