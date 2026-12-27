package irvine.oeis.a001;

/**
 * A001295 Triangle in which k-th number (0&lt;=k&lt;=n) in n-th row (0&lt;=n) is number of hexads in S(5,6,12) containing k given points and missing n-k given points.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001295 extends A001293 {

  /** Construct the sequence. */
  public A001295() {
    super(12, 6, 6);
  }
}
