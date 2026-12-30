package irvine.oeis.a372;

/**
 * A372655 Lexicographically earliest sequence of distinct nonnegative integers such that the dual Zeckendorf representations of two consecutive terms have no common missing Fibonacci number.
 * @author Gregory Morse
 */
public class A372655 extends A372654 {

  @Override
  protected long forbidden(final int n, final int last) {
    return mask(last);
  }
}
