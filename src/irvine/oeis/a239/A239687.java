package irvine.oeis.a239;

/**
 * A239687 Numbers n such that if n = a U b (where U denotes concatenation) then abs(sigma*(a) - sigma*(b)) = abs(sigma*(n) - n), where sigma*(n) is the sum of the anti-divisors of n.
 * @author Gregory Morse
 */
public class A239687 extends A239686 {

  /** Construct the sequence. */
  public A239687() {
    super(true);
  }
}
