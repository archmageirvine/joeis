package irvine.oeis.a196;

import irvine.oeis.InverseSequence;
import irvine.oeis.a078.A078498;

/**
 * A196934 a(n) is the first occurrence of n in sequence A078498.
 * @author Gregory Morse
 */
public class A196934 extends InverseSequence {

  /** Construct the sequence. */
  public A196934() {
    super(1, new A078498());
  }
}
