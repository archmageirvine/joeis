package irvine.oeis.a266;

/**
 * A266985 Least positive integer x such that n + x^3 = y^2 + z^5 for some positive integers y and z, or 0 if no such x exists.
 * @author Gregory Morse
 */
public class A266985 extends A266003 {

  /** Construct the sequence. */
  public A266985() {
    super(0, 1, 1, 3, 5);
  }
}
