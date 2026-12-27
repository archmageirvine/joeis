package irvine.oeis.a215;

import irvine.oeis.a208.A208776;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A215338 Cyclically smooth Lyndon words with 7 colors.
 * @author Gregory Morse
 */
public class A215338 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A215338() {
    super(1, new A208776(), 0);
    super.next(); // Skip the term at 0.
  }
}
