package irvine.oeis.a104;

/**
 * A104787 a(n) = greatest member of A047841 with n digits, or 0 if no such number exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104787 extends A104785 {

  /** Construct the sequence. */
  public A104787() {
    super((max, t) -> max.max(t));
  }
}
