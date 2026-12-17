package irvine.oeis.a130;

import irvine.oeis.gf.EgfSequence;

/**
 * A130915 Number of permutations in the symmetric group S_n in which cycle lengths are odd and greater than 1.
 * @author Georg Fischer
 */
public class A130915 extends EgfSequence {

  /** Construct the sequence. */
  public A130915() {
    super(0, "exp((0-x))*sqrt(((1+x)/(1-x)))");
  }
}
