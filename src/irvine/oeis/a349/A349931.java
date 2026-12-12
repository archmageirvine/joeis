package irvine.oeis.a349;

import irvine.oeis.FilterSequence;
import irvine.oeis.a013.A013929;
import irvine.oeis.a339.A339846;
import irvine.oeis.a339.A339890;

/**
 * A349931 Numbers that have an equal number of factorizations of even and odd length in both unordered and ordered manners.
 * @author Gregory Morse
 */
public class A349931 extends FilterSequence {

  /** Construct the sequence. */
  public A349931() {
    super(1, new A013929(), n -> new A339846().a(n).equals(new A339890().a(n)));
  }
}
