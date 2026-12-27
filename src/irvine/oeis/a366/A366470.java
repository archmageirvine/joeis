package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;
import irvine.oeis.a364.A364054;

/**
 * A366470 a(n) = A364054(n-1) mod prime(n-1).
 * @author Gregory Morse
 */
public class A366470 extends Combiner {

  /** Construct the sequence. */
  public A366470() {
    super(2, new A364054(), new A000040(), Z::mod);
  }
}
