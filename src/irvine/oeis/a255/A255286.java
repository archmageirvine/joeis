package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a253.A253091;

/**
 * A255286 Set x=3 in polynomial corresponding to A253091(n).
 * @author Gregory Morse
 */
public class A255286 extends LambdaSequence {

  /** Construct the sequence. */
  public A255286() {
    super(0, n -> A253091.encode(n, 3, true));
  }
}
