package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330122 MM-numbers of MM-normalized multiset partitions.
 * @author Gregory Morse
 */
public class A330122 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330122() {
    super(Mode.MINIMUM, true, true);
  }
}
