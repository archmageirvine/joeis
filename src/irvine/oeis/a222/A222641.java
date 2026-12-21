package irvine.oeis.a222;

import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A222641 Number of iterations in Collatz (3x+1) trajectory of n to reach 1 from the highest term.
 * @author Gregory Morse
 */
public class A222641 extends CollatzStatistic {

  /** Construct the sequence. */
  public A222641() {
    super(orbit -> Z.valueOf(orbit.size() - 1 - orbit.indexOf(Collections.max(orbit))));
  }
}
