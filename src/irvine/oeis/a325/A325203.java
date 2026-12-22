package irvine.oeis.a325;

import irvine.oeis.BijectiveNumeration;
import irvine.oeis.a011.A011557;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325203 a(n) is 10^n represented in bijective base-9 numeration.
 * @author Gregory Morse
 */
public class A325203 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A325203() {
    super(0, new A011557(), v -> BijectiveNumeration.encode(v, 9));
  }
}
