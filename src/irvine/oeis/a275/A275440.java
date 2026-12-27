package irvine.oeis.a275;

/**
 * A275440 Triangle read by rows: T(n,k) is the number of compositions of n into odd parts, having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/4)).
 * @author Gregory Morse
 */
public class A275440 extends A275438 {

  /** Construct the sequence. */
  public A275440() {
    super(k -> k % 2 == 1, 4);
  }
}
