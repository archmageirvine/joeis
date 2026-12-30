package irvine.oeis.a127;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014486;

/**
 * A127307 Positions of Dyck words beginning as UUD (110) in A014486/A063171.
 * @author Gregory Morse
 */
public class A127307 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A127307() {
    super(1, 0, new A014486(), k -> k.toString(2).startsWith("110"));
  }
}
