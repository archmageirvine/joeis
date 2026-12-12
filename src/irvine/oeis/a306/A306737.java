package irvine.oeis.a306;

import irvine.oeis.base.HighlyCompositeFactorizationArray;

/**
 * A306737 Irregular triangle where row n is a list of indices in A002110 with multiplicity whose product is A002182(n).
 * @author Gregory Morse
 */
public class A306737 extends HighlyCompositeFactorizationArray {

  /** Construct the sequence. */
  public A306737() {
    super(Mode.PRIMORIALS);
  }
}
