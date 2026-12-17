package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A362218 Three-column array read by rows: row n gives the unique ordered primitive Pythagorean triple (a,b,c) with a&lt;b such that (b+c)/a  = n.
 * @author Gregory Morse
 */
public class A362218 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A362218() {
    super(3, Z::valueOf);
  }
}
