package irvine.oeis.a398;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A398753 Squarefree composite numbers that are not also oblong.
 * @author Gregory Morse
 */
public class A398753 extends FilterSequence {

  /** Construct the sequence. */
  public A398753() {
    super(1, new A005117(), n -> !n.isOne() && !n.isProbablePrime() && !n.multiply(4).add(1).isSquare());
  }
}
