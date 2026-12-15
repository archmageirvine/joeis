package irvine.oeis.a368;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A368112
 * @author Gregory Morse
 */
public class A368112 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A368112() {
    super(1, 1, new A368109().skip(), new HashSet<Z>()::add);
  }
}
