package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a252.A252867;

/**
 * A253581 a(n) = A252867(n) AND A252867(n+2).
 * @author Gregory Morse
 */
public class A253581 extends Combiner {

  /** Construct the sequence. */
  public A253581() {
    super(0, new A252867(), new A252867().skip(2), Z::and);
  }
}
