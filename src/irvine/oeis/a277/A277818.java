package irvine.oeis.a277;

import irvine.oeis.a268.A268389;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277818 Index of the column where n is located in array A277820: a(n) = 1 + A268389(n).
 * @author Gregory Morse
 */
public class A277818 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277818() {
    super(1, new A268389(), k -> k.add(1));
  }
}
