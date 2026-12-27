package irvine.oeis.a261;

/**
 * A261237 Number of steps needed when starting from (3^(n+1))-1 and repeatedly applying the map that replaces k with k - (sum of digits in base-3 representation of k) to encounter the first number whose base-3 representation begins with a digit other than 2.
 * @author Gregory Morse
 */
public class A261237 extends A261234 {

  /** Construct the sequence. */
  public A261237() {
    super(true);
  }
}
