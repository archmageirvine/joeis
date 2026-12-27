package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330097 MM-numbers of VDD-normalized multiset partitions.
 * @author Gregory Morse
 */
public class A330097 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330097() {
    super(Mode.VDD, true, true);
  }
}
