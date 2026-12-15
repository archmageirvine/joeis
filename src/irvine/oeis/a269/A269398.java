package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;
import irvine.oeis.a233.A233271;

/**
 * A269398
 * @author Gregory Morse
 */
public class A269398 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269398() {
    super(1, new A179016().skip(2), terms(new A233271().skip(2)), terms(new A269390()), Recurse.BOTH);
  }
}
