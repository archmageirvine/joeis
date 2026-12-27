package irvine.oeis.a104;

/**
 * A104786 a(n) = least member of A047841 with n digits, or 0 if no such number exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104786 extends A104785 {

  /** Construct the sequence. */
  public A104786() {
    super((min, t) -> min.isZero() || min.compareTo(t) > 0 ? t : min);
  }
}
