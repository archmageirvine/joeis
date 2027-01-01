package irvine.oeis.a266;

/**
 * A266528 Least positive integer x such that n + x^5 = y^2 + z^3 for some positive integers y and z, or 0 if no such x exists.
 * @author Gregory Morse
 */
public class A266528 extends A266003 {

  /** Construct the sequence. */
  public A266528() {
    super(0, 1, 1, 5, 3);
  }
}
