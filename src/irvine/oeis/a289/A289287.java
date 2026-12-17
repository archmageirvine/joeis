package irvine.oeis.a289;

/**
 * A289287 Starting with a(1) = 1, a(n) = smallest nonnegative integer not yet in the sequence such that the last digit of a(n-1) plus the first digit of a(n) is equal to 9. The digit 0 is not allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A289287 extends A289283 {

  /** Construct the sequence. */
  public A289287() {
    super(9);
  }
}
