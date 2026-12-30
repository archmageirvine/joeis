package irvine.oeis.a364;

/**
 * A364246 a(1) = 1. Thereafter, a(n) is the least novel multiple of either prime(k+1) if rad(a(n-1)) = A002110(k), or Product_{prime q; q &lt; gpf(a(n-1)); and q!|a(n-1)} q otherwise.
 * @author Gregory Morse
 */
public class A364246 extends A364154 {

  /** Construct the sequence. */
  public A364246() {
    super(false, true);
  }
}
