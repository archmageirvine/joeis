package irvine.oeis.a324;

/**
 * A324832 Number of divisors d of n such that A323243(d) == 2 (mod 3).
 * @author Gregory Morse
 */
public class A324832 extends A324826 {

  /** Construct the sequence. */
  public A324832() {
    super(3, r -> r == 2);
  }
}
