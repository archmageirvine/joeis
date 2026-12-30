package irvine.oeis.a367;

/**
 * A367825 Array read by ascending antidiagonals: A(n, k) is the denominator of (R(n) - k)/(n + k), where R(n) is the digit reversal of n, with A(0, 0) = 1.
 * @author Gregory Morse
 */
public class A367825 extends A367824 {

  /** Construct the sequence. */
  public A367825() {
    super(true);
  }
}
