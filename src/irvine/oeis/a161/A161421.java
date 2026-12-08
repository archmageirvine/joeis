package irvine.oeis.a161;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A161421 First differences of A161420.
 * @author Gregory Morse
 */
public class A161421 extends DifferenceSequence {

  /** Construct the sequence. */
  public A161421() {
    super(0, new PrependSequence(new A161420(), 0));
  }
}
