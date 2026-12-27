package irvine.oeis.a131;

/**
 * A131823 Triangle read by rows of [2^(n+1) - (n+1)] terms where row n has the g.f.: Product_{i=0..n-1} (1 + x^(2^i))^(n-i) for n&gt;0, starting with a '1' in row 0.
 * @author Gregory Morse
 */
public class A131823 extends A131791 {

  /** Construct the sequence. */
  public A131823() {
    super(true);
  }
}
