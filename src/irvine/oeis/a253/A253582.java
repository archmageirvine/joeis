package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a252.A252867;

/**
 * A253582 a(n) = A252867(n) OR A252867(n+1).
 * @author Gregory Morse
 */
public class A253582 extends Combiner {

  /** Construct the sequence. */
  public A253582() {
    super(0, new A252867(), new A252867().skip(1), Z::or);
  }
}
