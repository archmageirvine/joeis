package irvine.oeis.a368;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A368185
 * @author Gregory Morse
 */
public class A368185 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A368185() {
    super(1, 1, new A368183().skip(), new HashSet<Z>()::add);
  }
}
