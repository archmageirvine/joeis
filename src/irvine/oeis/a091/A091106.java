package irvine.oeis.a091;

import irvine.oeis.gf.EgfSequence;

/**
 * A091106 a(0)=a(1)=-1. For n&gt;1: a(n)=Sum(i!i^2 Stirling2[n-1,i],i=2,..,n-1).
 *
 * E.g.f.: (exp(x)-1)^2/(2*(exp(x)-2)^2)-exp(x)
 * @author Georg Fischer
 */
public class A091106 extends EgfSequence {

  /** Construct the sequence. */
  public A091106() {
    super(0, "(((exp(x)-1)^2)/(2*((exp(x)-2)^2)))-exp(x)");
  }
}
