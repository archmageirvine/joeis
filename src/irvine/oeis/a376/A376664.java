package irvine.oeis.a376;

/**
 * A376664 Least number k such that there are A376663(n) partitions x_1 + ... + x_j = k such that the multinomial coefficient k!/(x_1! * ... * x_j!) is equal to n, i.e., the first row k of A036038 in which n appears A376663(n) times (or 0 if n = 0).
 * @author Gregory Morse
 */
public class A376664 extends A376663 {

  /** Construct the sequence. */
  public A376664() {
    super(true);
  }
}
