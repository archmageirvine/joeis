package irvine.oeis.a001;

/**
 * A001294 Triangle in which k-th number (0&lt;=k&lt;=n) in n-th row (0&lt;=n) is number of dodecads in Golay code G_24 containing k given points and missing n-k given points.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001294 extends A001293 {

  /** Construct the sequence. */
  public A001294() {
    super(24, 8, 12);
  }
}
