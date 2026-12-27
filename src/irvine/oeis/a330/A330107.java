package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330107 MM-numbers of brute-force normalized multiset partitions.
 * @author Gregory Morse
 */
public class A330107 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330107() {
    super(Mode.BRUTE, true, true);
  }
}
