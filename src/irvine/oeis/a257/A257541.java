package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A257541 The rank of the partition with Heinz number n.
 * @author Gregory Morse
 */
public class A257541 extends HeinzWords {

  /** Construct the sequence. */
  public A257541() {
    super(2, p -> p.length == 0 ? new Z[0] : new Z[] {Z.valueOf(p[0] - p.length)});
  }
}
