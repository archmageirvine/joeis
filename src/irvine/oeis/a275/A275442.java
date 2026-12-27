package irvine.oeis.a275;

/**
 * A275442 Triangle read by rows: T(n,k) is the number of compositions without 2's and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/4)).
 * @author Gregory Morse
 */
public class A275442 extends A275438 {

  /** Construct the sequence. */
  public A275442() {
    super(k -> k != 2, 4);
  }
}
