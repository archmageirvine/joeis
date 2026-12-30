package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A125975 Integers i, for which A125974(A125974(i)) = i.
 * @author Gregory Morse
 */
public class A125975 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A125975() {
    super(0, 0, new A125974(), (n, t) -> A125974.transform(t).equals(Z.valueOf(n)));
  }
}
