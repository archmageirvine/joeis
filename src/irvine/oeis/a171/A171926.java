package irvine.oeis.a171;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A171926 Position where A171921(n) first occurs in A171922.
 * @author Gregory Morse
 */
public class A171926 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171926() {
    super(1, 1, new A171922(), new HashSet<Z>()::add);
  }
}
