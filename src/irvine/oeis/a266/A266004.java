package irvine.oeis.a266;

/**
 * A266004 Least nonnegative integer y such that -n = x^4 - y^3 + z^2 for some nonnegative integers x and z, or -1 if no such y exists.
 * @author Gregory Morse
 */
public class A266004 extends A266003 {

  /** Construct the sequence. */
  public A266004() {
    super(1, -1, 0, 3, 4);
  }
}
