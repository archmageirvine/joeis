package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;
import irvine.oeis.a213.A213713;
import irvine.oeis.a233.A233271;

/**
 * A269397
 * @author Gregory Morse
 */
public class A269397 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269397() {
    super(1, new A233271().skip(2), terms(new A179016().skip(2)), terms(new A213713()), Recurse.BOTH);
  }
}
