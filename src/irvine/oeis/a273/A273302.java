package irvine.oeis.a273;

/**
 * A273302 Least nonnegative integer x such that n = x^2 + y^2 + z^2 + w^2 for some nonnegative integer y,z,w with x + 3*y + 5*z a square.
 * @author Gregory Morse
 */
public class A273302 extends A273294 {

  @Override
  protected long score(final long x, final long m) {
    return x;
  }
}
